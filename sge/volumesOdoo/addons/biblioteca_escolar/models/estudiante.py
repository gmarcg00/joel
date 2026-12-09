# -*- coding: utf-8 -*-

from odoo import models, fields, api


class estudiante(models.Model):
     _name = 'biblioteca_escolar.estudiante'
     _description = 'biblioteca_escolar.estudiante'

     name = fields.Char()
     curso = fields.Char()
     email = fields.Char()
     telefono = fields.Char()

     prestamos_estudiantes = fields.One2many(
          'biblioteca_escolar.prestamo',
          'prestamo_id'
     )