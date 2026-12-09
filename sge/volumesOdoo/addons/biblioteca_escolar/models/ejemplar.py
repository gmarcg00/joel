# -*- coding: utf-8 -*-

from odoo import models, fields, api


class ejemplar(models.Model):
     _name = 'biblioteca_escolar.ejemplar'
     _description = 'biblioteca_escolar.ejemplar'

     codigo_interno = fields.Char()
     estado = fields.Selection(selection=[('disponible','Disponible'),('prestado','Prestado'),('deteriorado','Deteriorado')])
     ubicacion = fields.Char()

     libro_id = fields.Many2one(
          'biblioteca_escolar.libro',
     )

     prestamos = fields.One2many(
          'biblioteca_escolar.prestamo',
          'prestamo_id'
     )