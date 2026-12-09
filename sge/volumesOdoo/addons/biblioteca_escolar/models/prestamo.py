# -*- coding: utf-8 -*-

from odoo import models, fields, api


class prestamo(models.Model):
     _name = 'biblioteca_escolar.prestamo'
     _description = 'biblioteca_escolar.prestamo'

     fecha_inicio = fields.Date()
     fecha_devolucion = fields.Date()
     devuelto = fields.Boolean()
     dias_retraso = fields.Char()

     prestamo_id = fields.Many2one(
          'biblioteca_escolar.ejemplar',
          'biblioteca_escolar.estudiante'
     )

     

